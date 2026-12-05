
using recruitmentBackend.Domain;
using recruitmentBackend.Persistence;
using recruitmentBackend.Contracts;
using recruitmentBackend.Telemetry;

namespace recruitmentBackend.Service;

public interface IOnboardingTaskService
{

    Task Create(OnboardingTask model, CancellationToken cancellationToken);
    Task<bool> Update(OnboardingTask model, CancellationToken cancellationToken);
    Task<OnboardingTask?> Get(IdentifierRequest identifier, CancellationToken cancellationToken);
    Task<IReadOnlyList<OnboardingTask>> GetAll(CancellationToken cancellationToken);
    Task<bool> Delete(IdentifierRequest identifier, CancellationToken cancellationToken);
    // ------------------------------
    // Single Associations
    // -------------------------------
    Task<bool> AssignEmployment(AssociationRequest request, CancellationToken cancellationToken);
    Task<bool> UnassignEmployment(AssociationRequest request, CancellationToken cancellationToken);
    Task<bool> AssignAssigneeCandidate(AssociationRequest request, CancellationToken cancellationToken);
    Task<bool> UnassignAssigneeCandidate(AssociationRequest request, CancellationToken cancellationToken);
    Task<bool> AssignAssigneeRecruiter(AssociationRequest request, CancellationToken cancellationToken);
    Task<bool> UnassignAssigneeRecruiter(AssociationRequest request, CancellationToken cancellationToken);
    Task<bool> AssignRelatedOffer(AssociationRequest request, CancellationToken cancellationToken);
    Task<bool> UnassignRelatedOffer(AssociationRequest request, CancellationToken cancellationToken);


}

public class OnboardingTaskService : IOnboardingTaskService
{
    private readonly ApplicationTelemetry _telemetry;
    private readonly IOnboardingTaskRepository _repository;
    private readonly ILogger<OnboardingTaskService> _logger;
    private readonly IServiceResolver _serviceResolver;


    public OnboardingTaskService(
        ApplicationTelemetry telemetry,
        IOnboardingTaskRepository repository,
        ILogger<OnboardingTaskService> logger,
        IServiceResolver serviceResolver)
    {
        _telemetry = telemetry;
        _repository = repository;
        _logger = logger;
        _serviceResolver = serviceResolver;
    }

    public async Task Create(OnboardingTask model, CancellationToken cancellationToken)
    {
        try
        {
            await _telemetry.Execute(
                "OnboardingTask",
                "CreateOnboardingTask",
                () => _repository.AddAsync(model, cancellationToken));
        }
        catch (Exception ex)
        {
            _logger.LogError(
                    ex,
                    "Unexpected error while creating Transaction.");
        }
    }

    public async Task<bool> Update(OnboardingTask model, CancellationToken cancellationToken)
    {
        try
        {
            var existing = await _repository.GetByIdAsync(model.Id, cancellationToken);
            if (existing is null)
            {
                return false;
            }
            existing.TaskName = model.TaskName;
            existing.DueDate = model.DueDate;
            existing.Completed = model.Completed;

            await _telemetry.Execute(
                "OnboardingTask",
                "UpdateOnboardingTask",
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

    public Task<OnboardingTask?> Get(IdentifierRequest identifier, CancellationToken cancellationToken)
    => _repository.GetByIdAsync(identifier.Id, cancellationToken);

    public Task<IReadOnlyList<OnboardingTask>> GetAll(CancellationToken cancellationToken)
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
                "OnboardingTask",
                "UpdateOnboardingTask",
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

    public async Task<bool> AssignEmployment(AssociationRequest request, CancellationToken cancellationToken)
    {

        var parent = await _repository.GetByIdAsync(request.ParentId, cancellationToken);
        if (parent is null)
        {
            _logger.LogError("No OnboardingTask found using Id {ParentId}", request.ParentId);
            return false;
        }

        try
        {
            var childRequest = new IdentifierRequest
            {
                Id = request.ChildId,
            };

            var child = await _serviceResolver.Get<EmploymentService>().Get(childRequest, cancellationToken);
            parent.Employment = child;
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

    public async Task<bool> UnassignEmployment(AssociationRequest request, CancellationToken cancellationToken)
    {
        var parent = await _repository.GetByIdAsync(request.ParentId, cancellationToken);
        if (parent is null)
        {
            _logger.LogError("No OnboardingTask found using Id {ParentId}", request.ParentId);
            return false;
        }

        try
        {
            parent.Employment = null;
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

    public async Task<bool> AssignAssigneeCandidate(AssociationRequest request, CancellationToken cancellationToken)
    {

        var parent = await _repository.GetByIdAsync(request.ParentId, cancellationToken);
        if (parent is null)
        {
            _logger.LogError("No OnboardingTask found using Id {ParentId}", request.ParentId);
            return false;
        }

        try
        {
            var childRequest = new IdentifierRequest
            {
                Id = request.ChildId,
            };

            var child = await _serviceResolver.Get<CandidateService>().Get(childRequest, cancellationToken);
            parent.AssigneeCandidate = child;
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

    public async Task<bool> UnassignAssigneeCandidate(AssociationRequest request, CancellationToken cancellationToken)
    {
        var parent = await _repository.GetByIdAsync(request.ParentId, cancellationToken);
        if (parent is null)
        {
            _logger.LogError("No OnboardingTask found using Id {ParentId}", request.ParentId);
            return false;
        }

        try
        {
            parent.AssigneeCandidate = null;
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

    public async Task<bool> AssignAssigneeRecruiter(AssociationRequest request, CancellationToken cancellationToken)
    {

        var parent = await _repository.GetByIdAsync(request.ParentId, cancellationToken);
        if (parent is null)
        {
            _logger.LogError("No OnboardingTask found using Id {ParentId}", request.ParentId);
            return false;
        }

        try
        {
            var childRequest = new IdentifierRequest
            {
                Id = request.ChildId,
            };

            var child = await _serviceResolver.Get<RecruiterService>().Get(childRequest, cancellationToken);
            parent.AssigneeRecruiter = child;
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

    public async Task<bool> UnassignAssigneeRecruiter(AssociationRequest request, CancellationToken cancellationToken)
    {
        var parent = await _repository.GetByIdAsync(request.ParentId, cancellationToken);
        if (parent is null)
        {
            _logger.LogError("No OnboardingTask found using Id {ParentId}", request.ParentId);
            return false;
        }

        try
        {
            parent.AssigneeRecruiter = null;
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

    public async Task<bool> AssignRelatedOffer(AssociationRequest request, CancellationToken cancellationToken)
    {

        var parent = await _repository.GetByIdAsync(request.ParentId, cancellationToken);
        if (parent is null)
        {
            _logger.LogError("No OnboardingTask found using Id {ParentId}", request.ParentId);
            return false;
        }

        try
        {
            var childRequest = new IdentifierRequest
            {
                Id = request.ChildId,
            };

            var child = await _serviceResolver.Get<OfferService>().Get(childRequest, cancellationToken);
            parent.RelatedOffer = child;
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

    public async Task<bool> UnassignRelatedOffer(AssociationRequest request, CancellationToken cancellationToken)
    {
        var parent = await _repository.GetByIdAsync(request.ParentId, cancellationToken);
        if (parent is null)
        {
            _logger.LogError("No OnboardingTask found using Id {ParentId}", request.ParentId);
            return false;
        }

        try
        {
            parent.RelatedOffer = null;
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
