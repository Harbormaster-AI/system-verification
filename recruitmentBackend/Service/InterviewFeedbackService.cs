
using recruitmentBackend.Domain;
using recruitmentBackend.Persistence;
using recruitmentBackend.Contracts;
using recruitmentBackend.Telemetry;

namespace recruitmentBackend.Service;

public interface IInterviewFeedbackService
{

    Task Create(InterviewFeedback model, CancellationToken cancellationToken);
    Task<bool> Update(InterviewFeedback model, CancellationToken cancellationToken);
    Task<InterviewFeedback?> Get(IdentifierRequest identifier, CancellationToken cancellationToken);
    Task<IReadOnlyList<InterviewFeedback>> GetAll(CancellationToken cancellationToken);
    Task<bool> Delete(IdentifierRequest identifier, CancellationToken cancellationToken);
    // ------------------------------
    // Single Associations
    // -------------------------------
    Task<bool> AssignInterview(AssociationRequest request, CancellationToken cancellationToken);
    Task<bool> UnassignInterview(AssociationRequest request, CancellationToken cancellationToken);
    Task<bool> AssignInterviewer(AssociationRequest request, CancellationToken cancellationToken);
    Task<bool> UnassignInterviewer(AssociationRequest request, CancellationToken cancellationToken);


}

public class InterviewFeedbackService : IInterviewFeedbackService
{
    private readonly ApplicationTelemetry _telemetry;
    private readonly IInterviewFeedbackRepository _repository;
    private readonly ILogger<InterviewFeedbackService> _logger;
    private readonly IServiceResolver _serviceResolver;


    public InterviewFeedbackService(
        ApplicationTelemetry telemetry,
        IInterviewFeedbackRepository repository,
        ILogger<InterviewFeedbackService> logger,
        IServiceResolver serviceResolver)
    {
        _telemetry = telemetry;
        _repository = repository;
        _logger = logger;
        _serviceResolver = serviceResolver;
    }

    public async Task Create(InterviewFeedback model, CancellationToken cancellationToken)
    {
        try
        {
            await _telemetry.Execute(
                "InterviewFeedback",
                "CreateInterviewFeedback",
                () => _repository.AddAsync(model, cancellationToken));
        }
        catch (Exception ex)
        {
            _logger.LogError(
                    ex,
                    "Unexpected error while creating Transaction.");
        }
    }

    public async Task<bool> Update(InterviewFeedback model, CancellationToken cancellationToken)
    {
        try
        {
            var existing = await _repository.GetByIdAsync(model.Id, cancellationToken);
            if (existing is null)
            {
                return false;
            }
            existing.Rating = model.Rating;
            existing.Comments = model.Comments;
            existing.SubmittedAt = model.SubmittedAt;
            existing.Recommendation = model.Recommendation;

            await _telemetry.Execute(
                "InterviewFeedback",
                "UpdateInterviewFeedback",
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

    public Task<InterviewFeedback?> Get(IdentifierRequest identifier, CancellationToken cancellationToken)
    => _repository.GetByIdAsync(identifier.Id, cancellationToken);

    public Task<IReadOnlyList<InterviewFeedback>> GetAll(CancellationToken cancellationToken)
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
                "InterviewFeedback",
                "UpdateInterviewFeedback",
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

    public async Task<bool> AssignInterview(AssociationRequest request, CancellationToken cancellationToken)
    {

        var parent = await _repository.GetByIdAsync(request.ParentId, cancellationToken);
        if (parent is null)
        {
            _logger.LogError("No InterviewFeedback found using Id {ParentId}", request.ParentId);
            return false;
        }

        try
        {
            var childRequest = new IdentifierRequest
            {
                Id = request.ChildId,
            };

            var child = await _serviceResolver.Get<InterviewService>().Get(childRequest, cancellationToken);
            parent.Interview = child;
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

    public async Task<bool> UnassignInterview(AssociationRequest request, CancellationToken cancellationToken)
    {
        var parent = await _repository.GetByIdAsync(request.ParentId, cancellationToken);
        if (parent is null)
        {
            _logger.LogError("No InterviewFeedback found using Id {ParentId}", request.ParentId);
            return false;
        }

        try
        {
            parent.Interview = null;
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

    public async Task<bool> AssignInterviewer(AssociationRequest request, CancellationToken cancellationToken)
    {

        var parent = await _repository.GetByIdAsync(request.ParentId, cancellationToken);
        if (parent is null)
        {
            _logger.LogError("No InterviewFeedback found using Id {ParentId}", request.ParentId);
            return false;
        }

        try
        {
            var childRequest = new IdentifierRequest
            {
                Id = request.ChildId,
            };

            var child = await _serviceResolver.Get<EmployeeService>().Get(childRequest, cancellationToken);
            parent.Interviewer = child;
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

    public async Task<bool> UnassignInterviewer(AssociationRequest request, CancellationToken cancellationToken)
    {
        var parent = await _repository.GetByIdAsync(request.ParentId, cancellationToken);
        if (parent is null)
        {
            _logger.LogError("No InterviewFeedback found using Id {ParentId}", request.ParentId);
            return false;
        }

        try
        {
            parent.Interviewer = null;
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




}
