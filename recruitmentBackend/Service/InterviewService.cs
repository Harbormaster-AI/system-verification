
using recruitmentBackend.Domain;
using recruitmentBackend.Persistence;
using recruitmentBackend.Contracts;
using recruitmentBackend.Telemetry;

namespace recruitmentBackend.Service;

public interface IInterviewService
{

    Task Create(Interview model, CancellationToken cancellationToken);
    Task<bool> Update(Interview model, CancellationToken cancellationToken);
    Task<Interview?> Get(IdentifierRequest identifier, CancellationToken cancellationToken);
    Task<IReadOnlyList<Interview>> GetAll(CancellationToken cancellationToken);
    Task<bool> Delete(IdentifierRequest identifier, CancellationToken cancellationToken);
    // ------------------------------
    // Single Associations
    // -------------------------------
    Task<bool> AssignApplication(AssociationRequest request, CancellationToken cancellationToken);
    Task<bool> UnassignApplication(AssociationRequest request, CancellationToken cancellationToken);

    Task<bool> AddToInterviewers(MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task<bool> RemoveFromInterviewers(MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task<bool> AddToFeedback(MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task<bool> RemoveFromFeedback(MultipleAssociationRequest request, CancellationToken cancellationToken);

}

public class InterviewService : IInterviewService
{
    private readonly ApplicationTelemetry _telemetry;
    private readonly IInterviewRepository _repository;
    private readonly ILogger<InterviewService> _logger;
    private readonly IServiceResolver _serviceResolver;


    public InterviewService(
        ApplicationTelemetry telemetry,
        IInterviewRepository repository,
        ILogger<InterviewService> logger,
        IServiceResolver serviceResolver)
    {
        _telemetry = telemetry;
        _repository = repository;
        _logger = logger;
        _serviceResolver = serviceResolver;
    }

    public async Task Create(Interview model, CancellationToken cancellationToken)
    {
        try
        {
            await _telemetry.Execute(
                "Interview",
                "CreateInterview",
                () => _repository.AddAsync(model, cancellationToken));
        }
        catch (Exception ex)
        {
            _logger.LogError(
                    ex,
                    "Unexpected error while creating Transaction.");
        }
    }

    public async Task<bool> Update(Interview model, CancellationToken cancellationToken)
    {
        try
        {
            var existing = await _repository.GetByIdAsync(model.Id, cancellationToken);
            if (existing is null)
            {
                return false;
            }
            existing.InterviewDate = model.InterviewDate;
            existing.Duration = model.Duration;
            existing.InterviewType = model.InterviewType;
            existing.Mode = model.Mode;
            existing.Outcome = model.Outcome;

            await _telemetry.Execute(
                "Interview",
                "UpdateInterview",
                () => _repository.UpdateAsync(existing, cancellationToken));
        }
        catch (Exception ex)
        {
            _logger.LogError(
                    ex,
                    "Unexpected error while creating Transaction.");
            return false;
        }
        return true;
    }

    public Task<Interview?> Get(IdentifierRequest identifier, CancellationToken cancellationToken)
    => _repository.GetByIdAsync(identifier.Id, cancellationToken);

    public Task<IReadOnlyList<Interview>> GetAll(CancellationToken cancellationToken)
    => _repository.GetAllAsync(cancellationToken);

    public async Task<bool> Delete(IdentifierRequest identifier, CancellationToken cancellationToken)
    {
        var existing = await _repository.GetByIdAsync(identifier.Id, cancellationToken);
        if (existing is null)
        {
            return false;
        }

        try
        {
            await _telemetry.Execute(
                "Interview",
                "UpdateInterview",
                () => _repository.DeleteAsync(existing, cancellationToken));
        }
        catch (Exception ex)
        {
            _logger.LogError(
                    ex,
                    "Unexpected error while creating Transaction.");
            return false;
        }
        return true;
    }

    public async Task<bool> AssignApplication(AssociationRequest request, CancellationToken cancellationToken)
    {

        var parent = await _repository.GetByIdAsync(request.ParentId, cancellationToken);
        if (parent is null)
        {
            _logger.LogError("No Interview found using Id {ParentId}", request.ParentId);
            return false;
        }

        try
        {
            var childRequest = new IdentifierRequest
            {
                Id = request.ChildId,
            };

            var child = await _serviceResolver.Get<ApplicationService>().Get(childRequest, cancellationToken);
            parent.Application = child;
            await Update(parent, cancellationToken);
        }
        catch (Exception ex)
        {
            _logger.LogError(
                    ex,
                    "Unexpected error while creating Transaction.");
            return false;
        }
        return true;
    }

    public async Task<bool> UnassignApplication(AssociationRequest request, CancellationToken cancellationToken)
    {
        var parent = await _repository.GetByIdAsync(request.ParentId, cancellationToken);
        if (parent is null)
        {
            _logger.LogError("No Interview found using Id {ParentId}", request.ParentId);
            return false;
        }

        try
        {
            parent.Application = null;
            await Update(parent, cancellationToken);
        }
        catch (Exception ex)
        {
            _logger.LogError(
                    ex,
                    "Unexpected error while creating Transaction.");
            return false;
        }
        return true;
    }


    public async Task<bool> AddToInterviewers(MultipleAssociationRequest request, CancellationToken cancellationToken)
    {
        try
        {
            await _telemetry.Execute(
                "Interview",
                "AddToInterviewers",
                () => _repository.AddToInterviewersAsync(request, cancellationToken));
        }
        catch (Exception ex)
        {
            _logger.LogError(
                    ex,
                    "Unexpected error while creating Transaction.");
            return false;
        }
        return true;
    }

    public async Task<bool> RemoveFromInterviewers(MultipleAssociationRequest request, CancellationToken cancellationToken)
    {
        try
        {
            await _telemetry.Execute(
                "Interview",
                "RemoveFromInterviewers",
                () => _repository.RemoveFromInterviewersAsync(request, cancellationToken));
        }
        catch (Exception ex)
        {
            _logger.LogError(
                    ex,
                    "Unexpected error while creating Transaction.");
            return false;
        }
        return true;
    }

    public async Task<bool> AddToFeedback(MultipleAssociationRequest request, CancellationToken cancellationToken)
    {
        try
        {
            await _telemetry.Execute(
                "Interview",
                "AddToFeedback",
                () => _repository.AddToFeedbackAsync(request, cancellationToken));
        }
        catch (Exception ex)
        {
            _logger.LogError(
                    ex,
                    "Unexpected error while creating Transaction.");
            return false;
        }
        return true;
    }

    public async Task<bool> RemoveFromFeedback(MultipleAssociationRequest request, CancellationToken cancellationToken)
    {
        try
        {
            await _telemetry.Execute(
                "Interview",
                "RemoveFromFeedback",
                () => _repository.RemoveFromFeedbackAsync(request, cancellationToken));
        }
        catch (Exception ex)
        {
            _logger.LogError(
                    ex,
                    "Unexpected error while creating Transaction.");
            return false;
        }
        return true;
    }



}
